def call () {
pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                checkoutCode(scm)
            }
        }
        stage('Build Modified Code') {
            steps {
                echo "Starting Maven build"
                buildMaven()
            }
        }
    }

}
}