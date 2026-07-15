import org.scalajs.linker.interface.ModuleSplitStyle

enablePlugins(ScalaJSPlugin)

name := "employee-app"
scalaVersion := "3.3.3"

scalaJSUseMainModuleInitializer := true

scalaJSLinkerConfig ~= {
  _.withModuleKind(ModuleKind.ESModule)
    // Utilisation d'un membre valide du package ModuleSplitStyle
    .withModuleSplitStyle(ModuleSplitStyle.FewestModules)
}

libraryDependencies ++= Seq(
  // Core scalajs-react library
  "com.github.japgolly.scalajs-react" %%% "core" % "4.0.0",
  // DOM manipulation bindings for Scala.js
  "org.scala-js" %%% "scalajs-dom" % "2.8.0"
)
