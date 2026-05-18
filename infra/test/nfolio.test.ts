import { Template } from 'aws-cdk-lib/assertions';
import * as cdk from 'aws-cdk-lib/core';
import { NfolioStack } from '../lib/nfolio-stack';

test(' provisions CloudFront and bucket', () => {
  const app = new cdk.App();
  const stack = new NfolioStack(app, 'TestNfolio');
  const template = Template.fromStack(stack);
  template.resourceCountIs('AWS::S3::Bucket', 1);
  template.resourceCountIs('AWS::CloudFront::Distribution', 1);
});
