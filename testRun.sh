#!/bin/bash
chmod +x testRun.sh

mvn clean test -DdefaultRestApiEnv=http://host.docker.internal:8080
