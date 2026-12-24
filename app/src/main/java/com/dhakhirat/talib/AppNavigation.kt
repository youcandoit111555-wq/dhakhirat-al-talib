"search" -> SearchScreen(
    query = searchText,
    onQueryChange = { searchText = it },
    words = repository.searchWords(searchText),
    expressions = repository.searchExpressions(searchText),
    shards = repository.searchShards(searchText),
    onWordClick = { word ->
        selectedWord = word
        returnPage = "search"
        page = "wordDetail"
    },
    onExpressionClick = { entry ->
        selectedExpression = entry
        returnPage = "search"
        page = "expressionDetail"
    },
    onShardClick = { entry ->
        selectedShard = entry
        returnPage = "search"
        page = "shardDetail"
    }
)
