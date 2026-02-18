pipeline
{
	agent any
stages
{
	stage("build")
	{
		steps
		{
		echo "building project"
		sh 'javac HelloWorld.java'
		}
	}
		stage("test")
		{
		steps
		{
		echo "testing HelloWorld"
		}
		}
	

}
}
