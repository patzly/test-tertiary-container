### Sample app to demonstrate a bug in Android 16 QPR 1 (up to beta 3.1) and QPR 2 beta 1 that breaks tertiary container colors in dark mode

The FABs in the app use tertiary color shades provided by the system.  
The expected result is made possible by using the system color resources `system_accent3_700` and `system_accent3_100` directly.  
The actual result makes use of the proper color role resources added in API 34, `system_tertiary_container_light/dark` and `system_on_tertiary_container_light/dark`, which for the dark theme results in incorrect colors (apparently taken from the light theme).
