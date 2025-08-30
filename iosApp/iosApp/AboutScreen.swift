//
//  AboutScreen.swift
//  iosApp
//
//  Created by Dev on 30.08.2025.
//


import SwiftUI

struct AboutScreen: View {
    var body: some View {
      NavigationStack {
        AboutView()
          .navigationTitle("About Device")
      }
    }
}

#Preview {
    AboutScreen()
}
