FROM openjdk:22-jdk
ADD target/student_app.jar student_app.jar
ENTRYPOINT ["java", "-jar", "/student_app.jar"]