#!/usr/bin/env python
# coding: utf-8

# In[24]:


sorted_data = data.sort_values(by = 'Income', ascending = False)
sorted_data


# In[26]:


male_data = data[data['Gender'] == 'Male']
male_data


# In[27]:


male_fre_data = male_data[male_data['Frequency_of_Purchases'] > 5]
male_fre_data


# In[31]:


churned_male_freq = male_fre_data.query('Churn_Status == "Yes"')
churned_male_freq


# In[32]:


churned_male_freq_city = churned_male_freq[churned_male_freq['City'].isin(['Chicago', 'Houston'])]
churned_male_freq_city


# In[36]:


data.head()


# In[37]:


data.loc[0:4, 'CustomerID':'Region']


# In[38]:


data.iloc[0:5, 0:6]


# In[39]:


data[(data['Customer_Lifespan_Months'] >= 2) & (data['Customer_Lifespan_Months'] <= 5)]

