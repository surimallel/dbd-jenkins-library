def call () {
    stage('Checkout') {
        echo "Checking out source code from SCM"
        checkout scm
    }
}