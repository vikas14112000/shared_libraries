def call(String repoUrl, String branch = "main", String credentialsId = null) {

    if (!repoUrl?.trim()) {
        error "repoUrl is required"
    }

    checkout([
        $class: 'GitSCM',
        branches: [[name: "*/${branch}"]],
        userRemoteConfigs: credentialsId ? [[
            url: repoUrl,
            credentialsId: credentialsId
        ]] : [[
            url: repoUrl
        ]],
        extensions: [
            [$class: 'CloneOption', shallow: true, depth: 1]
        ]
    ])
}
