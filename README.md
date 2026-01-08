
# ManPage

---

This is a library plugin that lets you add manual pages that users can view. The manual pages are not designed for 
programmers or developers of the plugins, but rather for the players and users.

This library does not handle rendering the manual pages, instead leaving that up to the developer who is using the 
library. This lets you customize it much further than most other libraries would allow.

## Installation
1. Make sure you have a server to install this plugin on. If you don't have one, you can follow [this tutorial](https://docs.papermc.io/paper/getting-started/).
2. Download the `.JAR` file from the releases on the right side of the screen.
3. Drag the `.JAR` file into your plugins folder and restart your server.

## Programming Usage
To register a new manual page, you can follow the code example below.
```java
ManPage.addManPage(
        this /*plugin instance*/,
        "manual" /*name of the page*/, 
        (Player player) -> {
        
	    // your code when the page is run.
});
```
The player passed into the lambda is the player who called the manual page. It is here that you can check permissions.

This only will register a namespaced page, though. For example, if your plugin is named `Minigame`, it will create a 
page called `minigame:manual`. You can create aliases for manual page.

To create an alias, you can do this:
```java
boolean success = ManPage.alias(this, "manual", "minigame_manual");
```
This will attempt to alias your page "manual" to the name "minigame_manual". If it is already taken by another 
plugin, the function returns false. The namespaced version is always correct.

You can define some fallback aliases if you want. The API will go through every alias you give, in order, until it 
finds one that isn't conflicting. To define these fallback aliases, you can call the function like this:
```java
boolean success = ManPage.alias(this, "manual", "minigame", "minigame_manual", 
        "my_third_attempt_at_having_a_minigame_manual");
```

> *To improve compatibility, it is recommended to check if the plugin is installed before using it. 
> This way, the user of your plugin can omit the manual plugin and it won't crash.*

## In-game Usage
You can type `/man <page>` to view a manual page.

Type `/man list` to view a list of every registered manual page.

## Compatibility
> ✅ it is compatible<br>
> ❓️ untested compatibility<br>
> ⚠️ not fully compatible<br>
> ❌ it is not compatible

| Version | Plugin Loader               | Compatible?     |
|---------|-----------------------------|-----------------|
| 1.21    | Paper<br/>Spigot<br/>Bukkit | ✅<br/>❓️<br/>❓️ |

## Safe example of loading the plugin
This code is expected to run in the `onEnable` function of your plugin. It will have to be modified if it is 
elsewhere, but it'll still work,
```java
if (getServer().getPluginManager().getPlugin("ManPage") != null) {
	ManPage.addManPage(this, "help", (Player p) -> {
		// code
        });
	ManPage.alias(this, "help", "help", "tutorial");
}
```