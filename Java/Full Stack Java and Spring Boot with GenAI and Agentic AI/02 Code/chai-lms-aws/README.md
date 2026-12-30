## Trust Policy

Create the IAM Role trust policy using the JSON below.

Before adding it, replace the following placeholders:

* `<AWS_ACCOUNT_ID>` → Your 12-digit AWS Account ID
* `<GITHUB_USERNAME_OR_ORG>` → Your GitHub username or organization name
* `<REPOSITORY_NAME>` → The GitHub repository that will deploy to AWS

For example, if your repository is `github.com/johndoe/chai-lms`, use:

`repo:johndoe/chai-lms:*`

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Principal": {
        "Federated": "arn:aws:iam::<AWS_ACCOUNT_ID>:oidc-provider/token.actions.githubusercontent.com"
      },
      "Action": "sts:AssumeRoleWithWebIdentity",
      "Condition": {
        "StringEquals": {
          "token.actions.githubusercontent.com:aud": "sts.amazonaws.com"
        },
        "StringLike": {
          "token.actions.githubusercontent.com:sub": "repo:<GITHUB_USERNAME_OR_ORG>/<REPOSITORY_NAME>:*"
        }
      }
    }
  ]
}
```
