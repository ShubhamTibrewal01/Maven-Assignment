# Geometry Multi-Module Maven Project

## Modules
- GeometryLibrary (v1.1.0): 2D shapes
- GeometryUtils (v1.1.0-SNAPSHOT): utilities
- ThreeDimensionalShapes (v1.1.0-SNAPSHOT): 3D shapes
- GeometryApp: demo app

## Build
mvn clean install

## Run
cd GeometryApp
mvn exec:java -Dexec.mainClass="com.example.app.MainApp"
