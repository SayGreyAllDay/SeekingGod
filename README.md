# Notch Hunter (Atlas Queue)

Version-tagged Minecraft structure seed queue, EV route planner, failure blacklist manager, and Baritone/Meteor export workbench for enchanted golden apple (Notch apple) hunts.

## Features

- **Queue View**: Prioritizes and tracks structure targets by Expected Value (EV), travel cost, and version tag compatibility.
- **Route Map**: Visualizes Nether and Overworld travel coordinates with distance metrics and routing steps.
- **Logoff View**: Risk assessment and player entity tracking for safe disconnects.
- **Blacklist Manager**: Excludes looted, griefed, or inaccessible structure locations to save routing overhead.
- **Routing Configuration**: Configurable travel modes (walking, elytra, highway), speed coefficients, and dimension conversion factors.
- **Export Workbench**: Direct export for Baritone, Meteor Client, and custom waypoint configs.

## Development

```bash
# Install dependencies
npm install

# Run dev server
npm run dev

# Run unit tests
npm test

# Typecheck & lint
npm run lint

# Build production bundle
npm run build
```

## GitHub Actions Release

Automated builds and releases are managed via `.github/workflows/build.yml`. Every push to `main` executes:
1. Java 21 compilation of the Fabric client mod and packaging into `notch-hunter-1.0.0+1.21.11.jar` and `atlas-queue-1.0.0+1.21.11.jar`
2. TypeScript typecheck and linting (`npm run lint`)
3. Planner algorithm regression tests (`npm test`)
4. Vite production bundle compilation (`npm run build`)
5. Standalone release archive packaging (`notch-hunter-release.zip`)
6. Automatic GitHub Release publishing with direct `.jar` and `.zip` asset downloads

