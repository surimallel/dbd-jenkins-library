def call () {
    stage('build Maven') {
        echo "Starting Maven build"
        sh "mvn -B clean package"

    }
}