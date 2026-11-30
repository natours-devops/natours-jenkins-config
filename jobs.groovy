def services = [
    'natours-tours-service',
    'natours-reviews-service',
    'natours-bookings-service',
    'natours-notification-service',
    'natours-api-gateway',
    // 'natours-frontend'
]

services.each { service ->

    pipelineJob("${service}-ci") {

        description("CI pipeline for ${service}")

        definition {
            cpsScm {
                scm {
                    git {
                        remote {
                            url("https://github.com/natours-devops/${service}.git")
                        }

                        branch('*/main')
                    }
                }

                scriptPath('Jenkinsfile')
                lightweight(true)
            }
        }
    }
}