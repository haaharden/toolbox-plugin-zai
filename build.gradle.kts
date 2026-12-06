plugins {
  id("toolbox.plugin.android")
}

android {
  namespace = "com.self.zai"
}

toolboxPlugin {
  id = "zai"
  name = "Zai 助手"
  version = "1.0.2"
  entryClass = "com.self.zai.ZaiPlugin"
  minHostApi = 1
  githubRepo = "haaharden/toolbox-plugin-zai"
}

dependencies {
  implementation(libs.androidx.webkit)
  implementation(libs.androidx.browser)
  implementation(libs.okhttp)

  testImplementation("org.json:json:20240303")
}
