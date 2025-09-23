pipeline {
    agent any

    tools {
        maven 'Maven 3.9.11'   // must match the Maven name in Jenkins Global Tool Config
        jdk 'Java 21'       // must match the JDK name in Jenkins
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test') {
            steps {
                bat 'mvn clean test'   // use 'sh' instead of 'bat' if Linux
            }
        }

        stage('Reports') {
            steps {
                junit '**/target/surefire-reports/*.xml'
            }
        }
    }
}
