# Use an official Node.js runtime as the base image
FROM node:22-alpine

# Set the working directory inside the container
WORKDIR /app

# Copy dependency manifests first to cache npm install
COPY package*.json ./

# Install exact dependencies from package-lock.json
RUN npm ci --only=production

# Copy the rest of the application source code
COPY . .

# Document the port the app listens on
EXPOSE 3000

# Run the application as a non-root user for security
USER node

# Start the app using exec form so it receives stop signals cleanly
CMD ["node", "src/index.js"]
