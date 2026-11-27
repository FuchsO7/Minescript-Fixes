# Minescript Fixes

## Introduction

This mod fixes two issues in [Minescript](https://github.com/maxuser0/minescript/). 
- Trigger chat listener on server system messages:
  - Since 26.1, the chat listener doesn't respond to server system messages. With this fix, chat listeners will also be triggered when receiving these types of messages.
- Allow special floating points in script value serialization:
  - As the name implies, this allows to serialize special floating point values such as NaN or Infinity in script values.
  - This affects Minescript functions, for example `get_entities()`, to allow such special floating points as return values. If in the given example an entity would contain NaN in its data, an exception will then not be thrown and the function returns normally.

## Configuration

The features can be enabled or disabled by setting their respective config variables in Minescript's config.txt. By default, both are **disabled**.
More information about Minescript's config is available in the [Minescript Documentation](https://minescript.net/docs#configuration).
```
# Add this to the config.txt to enable both features:
allow_special_floating_point_serialization=true
trigger_chat_listener_on_server_system_messages=true
```

## License

This project is available under the MIT license.
