package org.prudhvi.springboot.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "wikimedia_recentChange")
public class WikimediaData {
    @Id
    private String id;
    private String wikiEventData;

    public WikimediaData(String wikiEventData) {
        this.wikiEventData = wikiEventData;
    }
}
