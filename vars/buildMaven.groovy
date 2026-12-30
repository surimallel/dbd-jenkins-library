def call (String goals = 'clean package') {
    echo "Starting Maven build with goals: ${goals}"
    sh "mvn -B ${goals}"
}