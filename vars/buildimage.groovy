#!/user/bin/env groovy

def call() {
    echo 'building the docker image...'
    withCredentials([usernamePassword(credentialsId: 'docker-hub-repo', passwordVariable:'PASS', usernameVariable:'USER')])
    {
        sh 'docker build -t rajasimha23/myrepo:jam-2.0 .'
        sh 'echo $PASS | docker login -u $USER --password-stdin'
        sh 'docker push rajasimha23/myrepo:jam-2.0'
    }
}
