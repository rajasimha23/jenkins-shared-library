#!/user/bin/env groovy

import com.example.Docker

def call(String imageName) {
    return Docker(this).dockerPush(imageName)
}
