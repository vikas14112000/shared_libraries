def call(String repoUrl, String branch = "main", String credentialsId = null) {

    if (!repoUrl?.trim()) {
        error "repoUrl is required"
    }

    git url: repoUrl, branch: branch, credentialsId: credentialsId
}
