# 04 - Chat memory with @MemoryId

Keep a separate conversation history for each user, identified by a `@MemoryId` parameter.

## What it demonstrates

- `@MemoryId` marks the parameter that identifies the conversation.
- `chatMemoryProvider` creates one `MessageWindowChatMemory` per id.
- `MessageWindowChatMemory.withMaxMessages(10)` keeps only the most recent messages.

## What to expect

- Ana introduces her name.
- Luis asks for his name. The model should not know it, because Luis has his own memory.
- Ana asks again and gets her name back.

## Requirements

- JDK 21
- Maven 3.9 or later
- An Anthropic API key

## Run

```bash
export ANTHROPIC_API_KEY=your-key-here
mvn -q compile exec:java
```

## Author

Jose Said Olano Garcia
