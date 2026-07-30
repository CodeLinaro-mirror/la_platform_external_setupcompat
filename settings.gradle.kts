pluginManagement {
  repositories {
    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
      }
    }
    mavenCentral()
    gradlePluginPortal()
  }
}

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    google()
    mavenCentral()
  }
}

rootProject.name = "setupcompat"

val buildOut: String = System.getenv("ANDROID_HOST_OUT") ?: settingsDir.resolve("build").absolutePath

gradle.afterProject {
  layout.buildDirectory = rootProject.layout.projectDirectory.dir("${buildOut}/${group}/${name}")
  extra["buildOut"] = buildOut
}
