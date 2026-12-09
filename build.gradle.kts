allprojects {
    group = "cn.enaium"
    version = rootProject.property("version").toString()

    repositories {
        // MineConf is published here until the version this project depends on is on Maven Central.
        mavenLocal()
        mavenCentral()
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        maven("https://jitpack.io")
    }
}