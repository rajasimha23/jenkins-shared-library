#!/user/bin/env groovy

import com.example.Docker

def call() {
    return Docker(this).dockerLogin()
}
