#!/bin/bash
rm -rf lib
mkdir lib
curl -LO https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.14.4/junit-platform-console-standalone-1.14.4.jar
curl -LO https://repo.maven.apache.org/maven2/org/mockito/mockito-core/5.9.0/mockito-core-5.9.0.jar
curl -LO https://repo.maven.apache.org/maven2/net/bytebuddy/byte-buddy/1.18.9/byte-buddy-1.18.9.jar
curl -LO https://repo.maven.apache.org/maven2/net/bytebuddy/byte-buddy-agent/1.18.9/byte-buddy-agent-1.18.9.jar
curl -LO https://repo.maven.apache.org/maven2/org/objenesis/objenesis/3.6/objenesis-3.6.jar
curl -LO https://repo.maven.apache.org/maven2/org/jacoco/org.jacoco.agent/0.8.15/org.jacoco.agent-0.8.15-runtime.jar
curl -LO https://repo.maven.apache.org/maven2/org/jacoco/org.jacoco.cli/0.8.15/org.jacoco.cli-0.8.15-nodeps.jar
curl -LO https://github.com/checkstyle/checkstyle/releases/download/checkstyle-14.0.0/checkstyle-14.0.0-all.jar

# Using default Sun/Oracle Java standard. Google Java standard is located at https://raw.githubusercontent.com/checkstyle/checkstyle/master/src/main/resources/google_checks.xml
curl -LO https://raw.githubusercontent.com/checkstyle/checkstyle/master/src/main/resources/sun_checks.xml

mv ./*.jar lib
rm lib/dsa.jar

# Removes a few checks from the XML file
grep -v -e FinalParameters -e FinalClass -e DesignForExtension ./*_checks.xml > tmpfile

rm ./*_checks.xml
mv tmpfile checks.xml
mv checks.xml lib
