# **Spring Boot Gmail SMTP Mail Sender**

 A simple web application built with Spring Boot to send emails using Gmail’s SMTP server.

 # Setup
spring.mail.host=smtp.gmail.com

spring.mail.port=587

spring.mail.username=yourgmail@gmail.com

spring.mail.password=your-app-password

spring.mail.properties.mail.smtp.auth=true

spring.mail.properties.mail.smtp.starttls.enable=true

#run
# Clone the repo
git clone https://github.com/piyushsj02/emailSender.git
cd EmailSender

# Build and run
mvn spring-boot:run


## 📬 Example Request

Send a POST request to the `/email` endpoint with JSON body:


POST http://localhost:8080/email

application/json


  "to": "abc@gmail.com",
  
  "subject": "Testing mail",
  
  "text": "This is sample mail for testing purpose"
}
