package com.smartling.api.stringinstructions.v2;

import com.smartling.api.v2.client.AbstractApiFactory;
import com.smartling.api.v2.client.ClientFactory;

public class StringInstructionsApiFactory extends AbstractApiFactory<StringInstructionsApi>
{
    public StringInstructionsApiFactory()
    {
        super();
    }

    public StringInstructionsApiFactory(ClientFactory clientFactory)
    {
        super(clientFactory);
    }

    @Override
    protected Class<StringInstructionsApi> getApiClass()
    {
        return StringInstructionsApi.class;
    }
}
