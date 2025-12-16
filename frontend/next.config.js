/** @type {import('next').NextConfig} */
const nextConfig = {
  reactStrictMode: true,
  swcMinify: true,
  
  // Optimize images - enable optimization for production builds
  images: {
    domains: [],
    formats: ['image/avif', 'image/webp'],
    deviceSizes: [640, 828, 1200, 1920],
    imageSizes: [16, 32, 64, 96, 128, 256],
    unoptimized: false, // Enable optimization for faster builds
    minimumCacheTTL: 60,
  },
  
  compiler: {
    removeConsole: process.env.NODE_ENV === 'production',
  },
  
  // Optimize build performance - simplified for faster builds
  webpack: (config, { dev, isServer }) => {
    // Production optimizations - minimal for speed
    if (!dev) {
      // Use faster module IDs
      config.optimization.moduleIds = 'deterministic'
      // Enable runtime chunk for better caching
      config.optimization.runtimeChunk = 'single'
    }
    
    // Dev mode optimizations
    if (dev) {
      config.watchOptions = {
        poll: false,
        aggregateTimeout: 200,
        ignored: /node_modules/,
      }
      config.optimization = {
        ...config.optimization,
        minimize: false,
        removeAvailableModules: false,
        removeEmptyChunks: false,
        splitChunks: false,
      }
      config.resolve.symlinks = false
    }
    
    return config
  },
  
  // Disable source maps in production for faster builds
  productionBrowserSourceMaps: false,
  
  // Compress output
  compress: true,
  
  // Optimize fonts
  optimizeFonts: true,
  
  // Power optimizations
  poweredByHeader: false,
  
  // Reduce build output
  onDemandEntries: {
    maxInactiveAge: 25 * 1000,
    pagesBufferLength: 2,
  },
  
  // Static export for cPanel (if Node.js not available)
  output: 'export',
}

module.exports = nextConfig

