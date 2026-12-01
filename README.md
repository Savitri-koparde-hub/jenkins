# Java Student Management System

A console application for adding, listing, searching and deleting students.

## Requirements
Java JDK 21, Apache Maven and Git.

## Build and test
```bash
mvn clean package
java -cp target/jenkins-maven-demo-1.0.jar Main
```

The included JUnit tests check student identifiers and display formatting. Student records are stored in memory only.

## Jenkins
Create a Pipeline job using Pipeline script from SCM, Git, this repository, branch */main, and script path Jenkinsfile. Run a manual build first. The pipeline checks out, verifies tools, compiles, tests and archives the JAR.
