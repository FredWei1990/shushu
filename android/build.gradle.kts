allprojects {
    // 仓库统一在 settings.gradle.kts 的 dependencyResolutionManagement 中配置
    // （Flutter 3.50 起默认 PREFER_SETTINGS 模式，项目级 repositories 会报错）
}

val newBuildDir: Directory =
    rootProject.layout.buildDirectory
        .dir("../../build")
        .get()
rootProject.layout.buildDirectory.value(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
}
subprojects {
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
