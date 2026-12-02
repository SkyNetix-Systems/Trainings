#!/usr/bin/env python
# coding: utf-8

# In[ ]:


data2 = pd.read_excel('performance_data.xlsx')
data2.head()


# In[ ]:


joined_data = pd.merge(data, data2, on = 'CustomerID', how = 'inner')
joined_data.head()


# In[ ]:


joined_data.shape


# In[ ]:


additional_data = pd.read_excel('additional_data.xlsx')
additional_data.head()


# In[ ]:


final_data = (pd.concat([joined_data, additional_data])).reset_index(drop = True)
final_data.tail()


# In[ ]:


final_data = final_data.drop('CustomerID.1', axis = 1)
final_data.head()

