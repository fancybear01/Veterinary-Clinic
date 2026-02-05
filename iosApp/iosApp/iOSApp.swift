import SwiftUI
import ComposeApp

@main
struct iOSApp: App {

    init() {
        KoinHelperKt.startKoinDI()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}