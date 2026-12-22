pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    environment {
        REG_NO = '171'
        APP_NAME = 'shopcalc-171'
        HOST_PORT = '8171'
        CONTAINER_PORT = '8080'
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn -B -DskipTests package'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -t ${APP_NAME}:${BUILD_NUMBER} ."
            }
        }

        stage('Approval') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    input message: "Deploy ${APP_NAME}:${BUILD_NUMBER} to port ${HOST_PORT}?"
                }
            }
        }

        stage('Deploy') {
            steps {
                sh """
                    docker rm -f ${APP_NAME} || true
                    docker run -d --name ${APP_NAME} \
                      -e REG_NO=${REG_NO} \
                      -p ${HOST_PORT}:${CONTAINER_PORT} \
                      ${APP_NAME}:${BUILD_NUMBER}
                """
            }
        }

stage('Smoke Test') {
            steps {
                sh """
                    for i in 1 2 3 4 5 6 7 8 9 10; do
                      if curl -sf "http://localhost:${HOST_PORT}/score?x=5" >/dev/null; then
                        break
                      fi
                      sleep 2
                    done
                    val1=\$(curl -sf "http://localhost:${HOST_PORT}/score?x=5")
                    val2=\$(curl -sf "http://localhost:${HOST_PORT}/score?x=10")
                    echo "score(5)=\$val1 score(10)=\$val2"
                    echo "\$val1" | grep -q '"score":12.0'
                    echo "\$val2" | grep -q '"score":22.0'
                """
            }
        }
    }

    post {
        success {
            echo "SUCCESS: ${APP_NAME} build #${BUILD_NUMBER} deployed on port ${HOST_PORT}."
            sh "docker image prune -f || true"
        }
        failure {
            echo "FAILURE: ${APP_NAME} build #${BUILD_NUMBER} failed."
            sh "docker image prune -f || true"
        }
    }
}
