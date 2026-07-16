# Application Debugging Notes

Just a quick reference for debugging Angular and Java applications.

### Angular (Chrome DevTools)
- Use the **Elements** tab to inspect the DOM if styles or layouts look weird.
- The **Console** tab is my best friend for runtime errors.
- Found out I can debug `.ts` files directly in the **Sources** tab (if source maps are on).
- **Network** tab helps to see if the HTTP requests (like my JWT token header) are actually being sent.

### VS Code Debugging
I configured `launch.json` so I can press F5 and hit breakpoints in my TypeScript files right inside VS Code instead of Chrome. Much easier!

*Self-Study Quiz: Completed.*
