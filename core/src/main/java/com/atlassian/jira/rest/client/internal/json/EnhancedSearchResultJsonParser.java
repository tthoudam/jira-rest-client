package com.atlassian.jira.rest.client.internal.json;

import com.atlassian.jira.rest.client.api.domain.Issue;
import com.atlassian.jira.rest.client.api.domain.SearchResult;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import java.util.Collections;

public class EnhancedSearchResultJsonParser implements JsonObjectParser<SearchResult> {
    @Override
    public SearchResult parse(JSONObject json) throws JSONException {
        final JSONArray issuesJsonArray = json.getJSONArray("issues");
        final String nextPageToken = json.has("nextPageToken") ?json.getString("nextPageToken"):null;

        final Iterable<Issue> issues;
        if (issuesJsonArray.length() > 0) {
            final IssueJsonParser issueParser = new IssueJsonParser(json.getJSONObject("names"), json.getJSONObject("schema"));
            final GenericJsonArrayParser<Issue> issuesParser = GenericJsonArrayParser.create(issueParser);
            issues = issuesParser.parse(issuesJsonArray);
        } else {
            issues = Collections.emptyList();
        }
        return new SearchResult(issues, nextPageToken);
    }
}
