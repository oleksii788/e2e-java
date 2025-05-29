### Before you start:

* Make sure Maven v3.6.3 is installed
* Add 'Cucumber for Java', 'Gherkin', 'Lombok' plugins in IDE

### Test execution:

```mvn clean test```

#### Run tests on custom environment:

- ```-DdefaultRestApiEnv="http://localhost:8080/" ``` will execute on custom REST API
  environment (default:http://localhost:8080/)
- ```-Dcucumber.filter.tags='@regression and not '``` will execute tests with "@regression" hook (note:
  regression testing suit)

### Run tests in docker container:

```docker-compose build```

```docker-compose up```