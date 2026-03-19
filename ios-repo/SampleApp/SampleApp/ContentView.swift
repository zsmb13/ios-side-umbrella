import SwiftUI
// import umbrella  // Uncomment after first `embedAndSignAppleFrameworkForXcode` run

struct ContentView: View {
    var body: some View {
        VStack {
            Image(systemName: "globe")
                .imageScale(.large)
                .foregroundStyle(.tint)
            Text("Hello, World!")
        }
        .padding()
    }
}

#Preview {
    ContentView()
}
