// Scala のバージョン指定
scalaVersion := "2.12.7"

// コンパイル時の警告設定
scalacOptions ++= Seq(
  "-deprecation", // 非推奨APIの警告
  "-feature",     // 言語機能の警告
  "-unchecked",   // unchecked警告
  "-Xlint"        // lint警告
)

// OS 名を表す SettingKey を定義
val osName: SettingKey[String] = SettingKey[String]("osName")

// 実行環境の OS に応じて値を切り替える
osName := (System.getProperty("os.name") match {
  case name if name.startsWith("Linux")   => "linux"
  case name if name.startsWith("Mac")     => "mac"
  case name if name.startsWith("Windows") => "win"
  case _ => throw new Exception("Unknown platform!")
})

// JavaFX の依存関係（OSごとに違うバイナリを取得）
libraryDependencies += "org.openjfx" % "javafx-base" % "11-ea+25" classifier osName.value
libraryDependencies += "org.openjfx" % "javafx-controls" % "11-ea+25" classifier osName.value
libraryDependencies += "org.openjfx" % "javafx-fxml" % "11-ea+25" classifier osName.value
libraryDependencies += "org.openjfx" % "javafx-graphics" % "11-ea+25" classifier osName.value
libraryDependencies += "org.openjfx" % "javafx-web" % "11-ea+25" classifier osName.value

// assembly 時のファイル衝突（merge）ルール
assembly / assemblyMergeStrategy := {
  // Java 9+ の module-info.class が重複するため
  case PathList("module-info.class") =>
    MergeStrategy.first

// それ以外はデフォルトの戦略に任せる
  case x =>
    (assembly / assemblyMergeStrategy).value(x)
}
