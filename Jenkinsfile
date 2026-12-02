pipeline{
    agent any
    stages{
        stage('checkout'){
            steps{
                checkout scm
            }
        }
        stage('build'){
            steps{
                echo 'complining java application'
                bat 'javac app.java apptest.java'
            }
        }
        stage('test'){
            steps{
                echo 'running java application'
                bat 'java -cp . apptest'
            }
        }
        stage('run application'){
                steps{
                    echo 'running java application'
                    bat 'java -cp . app'
                }
            }
    }
post{
    
        success{
            echo 'ci pipeline completed successfully'
        }
        failure{
            echo 'ci pipeline failed'
        }
    }
}
