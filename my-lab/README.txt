README - How to run the project

1. Prerequisites
Before running this project, the following requirements must be met:
 -Java JDK
 -Operating system: Ubuntu / Linux
 -The following Jar files must be available:
    - winstone.jar
    - org.json-jar
    - sqlite-jdbc-3.48.0.0.jar

2. Running the prjoject on Ubuntu
Use cd my-lab to move to a location where you can connect to the project.
Run the ./clean.sh file first to clean up unnecessary .class files and connections in this project.
Next, run the compile_servlet_and start_winstone.sh file to compile and run the Winstone server at Ubuntu operation.
To answer the four questions using curl and wget according to the project structure, the commands would look like this:

    1- Alla lärares uppdrag (assignments):
curl "http://localhost:8080/v1?format=json"
curl "http://localhost:8080/v1?format=xml"

    2- Alla uppdrag ett visst datum (YYYY-mm-dd):
curl "http://localhost:8080/v1?format=json&day=2018-01-17"
curl "http://localhost:8080/v1?format=xml&day=2018-01-17"

    3- Alla uppdrag för en viss vikarie (via substitute_id):
curl "http://localhost:8080/v1?format=json&substitute_id=5"
curl "http://localhost:8080/v1?format=xml&substitute_id=3"

    4- Alla uppdrag för en viss vikarie (via substitute_id) ett visst datum:
curl "http://localhost:8080/v1?format=json&substitute_id=1&day=2018-01-17"
curl "http://localhost:8080/v1?format=xml&substitute_id=1&day=2018-01-17"

Further checks regarding format, content type, and bad requests, not found...
- Check Json content type (200):
curl -I "http://localhost:8080/v1?format=json&day=2018-01-16"

- Check Xml content type (200):
curl -I "http://localhost:8080/v1?format=xml&day=2018-01-16"

-Check bad request (400):
curl -v "http://localhost:8080/v1?format=pixel&day=2018-01-16"
wget -S "http://localhost:8080/v1?format=pixel&day=2018-01-16"

- Check Not Found (404):
curl -v "http://localhost:8080/v1?format=json&day=2099-12-31"
wget -S "http://localhost:8080/v1?format=xml&day=2099-12-31"

- Verify the actual data:
    - Json format:
wget -qO- test.json "http://localhost:8080/v1?format=json&day=2018-01-16"

    - Xml format:
wget -qO- "http://localhost:8080/v1?format=xml&day=2018-01-16"
