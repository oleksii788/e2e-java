package test.utils;

import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.*;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import io.cucumber.datatable.DataTable;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import test.restApi.domain.ExpectedParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utils {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static String generateBodyData(final DataTable dataTable) {
        return replaceRandomPlaceholders(generateBodyDataString(parseExpectedDataTableParams(dataTable)));
    }

    public static String replaceRandomPlaceholders(String input) {
        Matcher m = Pattern.compile("randomString(\\d+)?").matcher(input);
        StringBuffer result = new StringBuffer();

        while (m.find()) {
            String digits = m.group(1);
            int length = (digits != null) ? Integer.parseInt(digits) : 10;
            String random = Utils.generateRandomString(length);
            m.appendReplacement(result, Matcher.quoteReplacement(random));
        }
        m.appendTail(result);
        return result.toString();
    }
    private static String generateBodyDataString(List<ExpectedParam> paramsList) {
        ObjectNode rootNode = mapper.createObjectNode();
        paramsList.forEach(param -> setJsonPointerValue(rootNode,
                JsonPointer.compile(param.getPath()
                        .replaceAll("\\[", "/")
                        .replaceAll("\\.", "/")
                        .replace("$", "")),
                (param.getValue() == null) ? null :
                        (param.getValue() instanceof Integer) ? new IntNode(((Integer) param.getValue())) :
                                (isList(param.getValue())) ? (ArrayNode) parseListNode(param.getValue()) :
                                        (param.getValue() instanceof Float) ? new FloatNode((Float) param.getValue()) :
                                                (param.getValue() instanceof Boolean) ? BooleanNode.valueOf(((Boolean) param.getValue())) :
                                                        new TextNode(String.valueOf(param.getValue()))));
        return rootNode.toString();
    }

    @SneakyThrows
    public static List<ExpectedParam> parseExpectedDataTableParams(
            final DataTable dataTable) {
        List<ExpectedParam> paramsTable = new ArrayList<>();
        //with removing first raw with description
        dataTable.asLists().stream().skip(1).forEach(k -> {
            ExpectedParam paramObj = new ExpectedParam();
            paramObj.setPath(k.get(2));
            setExpectedParamValue(paramObj, k.get(0), k.get(1));
            paramsTable.add(paramObj);
        });
        return paramsTable;
    }

    private static void setJsonPointerValue(ObjectNode node, JsonPointer pointer, JsonNode value) {
        JsonPointer parentPointer = pointer.head();
        JsonNode parentNode = node.at(parentPointer);
        String fieldName = pointer.last().toString().substring(1);

        if (parentNode.isMissingNode() || parentNode.isNull()) {
            parentNode = StringUtils.isNumeric(fieldName) ? mapper.createArrayNode() : mapper.createObjectNode();
            setJsonPointerValue(node, parentPointer, parentNode); // recursively reconstruct hierarchy
        }

        if (parentNode.isArray()) {
            ArrayNode arrayNode = (ArrayNode) parentNode;
            int index = Integer.parseInt(fieldName);
            // expand array in case index is greater than array size (like JavaScript does)
            for (int i = arrayNode.size(); i <= index; i++) {
                arrayNode.addNull();
            }
            arrayNode.set(index, value);
        } else if (parentNode.isObject()) {
            ((ObjectNode) parentNode).set(fieldName, value);
        } else {
            throw new IllegalArgumentException("`" + fieldName + "` can't be set for parent node `"
                    + parentPointer + "` because parent is not a container but " + parentNode.getNodeType().name());
        }
    }

    private static void setExpectedParamValue(
            ExpectedParam paramObj,
            final String key,
            final String value) {
        if (value == null || value.equals("null")) {
            paramObj.setValue(null);
        } else {
            paramObj.setValue(
                    (StringUtils.isNumeric(value) && isInt(value)) ? Integer.parseInt(value) :
                            (isFloat(value) ? Float.parseFloat(value) :
                                    (isBoolean(value)) ? (Boolean.valueOf(value)) :
                                            (isList(value)) ? (parseList(Objects.requireNonNull(value))) :
                                                    value));
        }
        paramObj.setName(key);
    }

    private static boolean isFloat(Object value) {
        try {
            Float.parseFloat(value.toString());
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    private static boolean isBoolean(Object value) {
        return "true".equals(value) || "false".equals(value);
    }

    private static boolean isInt(Object value) {
        return value instanceof Integer || (value instanceof String && ((String) value).matches("-?\\d+"));
    }

    private static boolean isList(Object value) {
        try {
            parseList(value);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    @SneakyThrows
    @SuppressWarnings("rawtypes")
    private static List parseList(Object value) {
        if (value.toString().contains("[") && value.toString().contains("]"))
            return convertJsonArray(JsonParser.parseString(value.toString()).getAsJsonArray());
        else throw new Exception("Not an array string");
    }

    @SuppressWarnings("rawtypes")
    private static List convertJsonArray(final JsonArray jsonArray) {
        List<Object> result = new ArrayList<>();
        for (JsonElement jsonElement : jsonArray) {
            if (jsonElement.isJsonArray()) {
                result.add(convertJsonArray(jsonElement.getAsJsonArray()));
            } else if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (jsonPrimitive.isNumber()) {
                    Number number = jsonPrimitive.getAsNumber();
                    if (number instanceof Integer || number.intValue() == number.doubleValue()) {
                        result.add(number.intValue());
                    } else {
                        result.add(number.floatValue());
                    }
                } else {
                    result.add(jsonPrimitive.getAsString());
                }
            }
        }
        return result;
    }

    @SneakyThrows
    private static ArrayNode parseListNode( Object value) {
        return new ObjectMapper().valueToTree(value);
    }

    public static String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }

        return sb.toString();
    }
}