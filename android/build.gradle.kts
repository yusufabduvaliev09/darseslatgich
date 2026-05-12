// 1. Сначала скачиваем плагины
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Подключаем плагин Google Services для Firebase
        classpath("com.google.gms:google-services:4.4.1")
    }
}

// 2. Настраиваем репозитории для всех модулей
allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// 3. Настройка путей сборки (твоя кастомная логика)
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

// 4. Задача для очистки проекта
tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}