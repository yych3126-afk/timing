plugins {
    id("com.android.application")
}

android {
    // 注意：下面的包名要和你创建项目时的包名一致，不一致就改成你自己的
    namespace = "com.example.habitapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.habitapp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    // 基础官方依赖
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation(libs.activity)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    // Room 数据库（核心持久化组件）
    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")

    // RecyclerView 列表组件
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // 打卡日历组件
    implementation("com.github.prolificinteractive:material-calendarview:2.0.1")

    // CardView 卡片布局
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("com.jakewharton.threetenabp:threetenabp:1.4.4")
}