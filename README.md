# ClientWS – SOAP Web Service Client

## 📌 Project Overview

ClientWS is a Java-based SOAP Web Service client developed using Maven and JAX-WS.

The project provides client-side access to banking web service operations, including account management and currency conversion.

## 🚀 Technologies Used

- Java 25
- Maven
- JAX-WS
- SOAP Web Services
- XML / WSDL

## 📂 Project Structure

```text
clientWS/
├── src/
│   └── main/
│       └── java/
│           ├── org/example/
│           │   └── Main.java
│           └── proxy/client/
│               ├── AccountList.java
│               ├── AccountListResponse.java
│               ├── BancAccount.java
│               ├── ClientWS.java
│               ├── ConvertEuroToDH.java
│               ├── ConvertEuroToDHResponse.java
│               ├── Ebank.java
│               ├── EbankServer.java
│               ├── GetAcoont.java
│               ├── GetAcoontResponse.java
│               ├── ObjectFactory.java
│               └── package-info.java
├── pom.xml
└── README.md
```

## ⚙️ Configuration

The project uses Maven to manage dependencies and build the application.

The JAX-WS Maven plugin is configured to generate Java client classes from a WSDL endpoint.

**WSDL endpoint:**
```text
http://localhost:2480/?wsdl
```

Make sure the corresponding Web Service is running before generating the client classes.

## 🔧 Build the Project

Clone the repository:

```bash
git clone https://github.com/jaidiayoub55-spec/clientWS.git
```

Navigate to the project directory:

```bash
cd clientWS
```

Compile the project:

```bash
mvn clean compile
```

## 📚 Main Features

- SOAP Web Service communication.
- Banking account operations.
- Account information retrieval.
- Currency conversion from Euro to Moroccan Dirham (DH).
- Java client integration with JAX-WS.

## 👨‍💻 Author

**Ayoub Jaidi**

GitHub: [@jaidiayoub55-spec](https://github.com/jaidiayoub55-spec)
