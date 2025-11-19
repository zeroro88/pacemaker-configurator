# Pacemaker Configurator

Medical application for reading and setting pacemaker device data, designed for doctor use.

## Overview

This application provides a graphical interface for medical professionals to:
- Connect to pacemaker devices
- Read current device settings and patient data
- Modify device parameters as needed
- Store patient records and device history
- Generate reports for medical review

## Features

- Secure connection to pacemaker devices via serial/Bluetooth
- Intuitive UI for medical professionals
- Patient data management
- Device configuration management
- Data logging and reporting
- HIPAA compliant data handling

## Technical Stack

- Java 17
- JavaFX for UI
- SQLite for local data storage
- Maven for build management

## Prerequisites

- Java JDK 17 (Eclipse Temurin recommended)
- Apache Maven 3.6 or higher

## Building and Running

To build the application:
```bash
mvn clean package
```

To run the application:
```bash
mvn javafx:run
```

## License

This project is licensed under the MIT License.

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a pull request