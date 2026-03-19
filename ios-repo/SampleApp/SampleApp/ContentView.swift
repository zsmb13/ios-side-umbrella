import SwiftUI
import umbrella

struct ContentView: View {
    var body: some View {
        VStack(spacing: 16) {
            Text(FeatureA.shared.hello())
            Text(FeatureB.shared.hello())
        }
        .padding(24)
    }
}

#Preview {
    ContentView()
}
