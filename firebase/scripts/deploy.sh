#!/bin/bash

# Firebase Deployment Script for Chat App

echo "🚀 Starting Firebase deployment..."

# Check if Firebase CLI is installed
if ! command -v firebase &> /dev/null; then
    echo "❌ Firebase CLI not found. Installing..."
    npm install -g firebase-tools
fi

# Login to Firebase (if not already logged in)
echo "🔐 Checking Firebase authentication..."
firebase login

# Select Firebase project
echo "📦 Selecting Firebase project..."
firebase use default

# Deploy Firestore rules
echo "📝 Deploying Firestore rules..."
firebase deploy --only firestore:rules

# Deploy Firestore indexes
echo "📊 Deploying Firestore indexes..."
firebase deploy --only firestore:indexes

# Deploy Storage rules
echo "💾 Deploying Storage rules..."
firebase deploy --only storage

# Deploy Realtime Database rules
echo "🔥 Deploying Realtime Database rules..."
firebase deploy --only database

# Build web app
echo "🏗️  Building web application..."
cd ..
./gradlew :webApp:browserProductionWebpack

# Deploy web app to Firebase Hosting
echo "🌐 Deploying web app to Firebase Hosting..."
cd firebase
firebase deploy --only hosting

echo "✅ Deployment complete!"
echo "🎉 Your chat app is now live!"
