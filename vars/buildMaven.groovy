def call (String goals = 'clean test') {
    echo "Starting Maven build with goals: ${goals}"
    sh "mvn -B ${goals}"
}