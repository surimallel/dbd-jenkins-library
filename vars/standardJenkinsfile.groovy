def call () {
pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                echo "Checking out source code from SCM"
                checkout()
            }
        }
        stage('Build') {
            steps {
                echo "Starting Maven build"
                buildMaven()
            }
        }
    }

}
}