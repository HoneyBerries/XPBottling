plugins {
	java
	alias(libs.plugins.run.paper)
}

version = providers.gradleProperty("plugin_version").get()
group = providers.gradleProperty("maven_group").get()

java.toolchain.languageVersion = JavaLanguageVersion.of(25)

repositories {
	maven {
		name = "papermc"
		url = uri("https://repo.papermc.io/repository/maven-public/")
	}
	mavenCentral()
}

dependencies {
	compileOnly(libs.paper.api)
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
	options.encoding = "UTF-8"
}

tasks.runServer {
	minecraftVersion("26.3")
}
