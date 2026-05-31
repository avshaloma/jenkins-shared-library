def buildApp() {
    echo 'Building application from shared library...'
}

def deployApp(String environment) {
    echo "Deploying application to ${environment} from shared library..."
}

def cleanup() {
    echo 'Cleaning up from shared library...'
}
