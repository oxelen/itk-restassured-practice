pipeline {
	agent any

	tools {
		maven 'Maven-3'
	}

	parameters {
		string(name: 'YOUTRACK_BASE_URL', defaultValue: 'http://localhost:8080', description: 'base url of stage')
		string(name: 'YOUTRACK_ADMIN_LOGIN', defaultValue: 'admin')
		booleanParam(name: 'PARALLEL', defaultValue: true, description: 'Is parallel enabled')
	}

	stages {
		stage('Checkout') {
			steps {
				checkout scm
			}
		}

		stage('Build') {
			steps {
				sh 'mvn clean compile'
			}
		}

		stage('API tests') {
			environment {
				SYS_ADMIN_TOKEN = credentials('youtrack-api-token')
			}

			steps {
				echo "Параметр Jenkins = ${params.YOUTRACK_BASE_URL}"
				sh 'echo "URL в окружении агента = $YOUTRACK_BASE_URL"'
				script {
					if (params.PARALLEL) {
						sh 'mvn clean test'
					} else {
						sh 'mvn -Psame-thread clean test'
					}
				}
			}
		}
	}
}