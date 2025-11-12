import { ParamList } from "@/types/paramList";
import { NativeStackScreenProps } from "@react-navigation/native-stack";
import { useEffect, useState } from "react";
import { Image, StyleSheet, Text, View } from "react-native";

export default function Details(props: NativeStackScreenProps<ParamList, "Details">) {
    const [aluno, setAluno] = useState<Aluno>({
        id: 0,
        firstName: "",
        lastName: "",
        avatar: ""
    });
    const { route } = props;
    const { id } = route.params;

    const fetchAluno = async () => {
        const response = await fetch(`https://6414e8c38dade07073cb2a6a.mockapi.io/api/v1/users/${id}`)
        const data: Aluno = await response.json();
        data.avatar = 'https://tse1.mm.bing.net/th?id=OIF.jJN%2fF7nNo0C99uxC%2fuJ10A&rs=1&pid=ImgDetMain'
        setAluno(data);
    }
    useEffect(() => {
        fetchAluno();
    }, [])
    return (
        <View style={style.alunoDetails}>
            <Image
                style={style.avatar}
                source={{ uri: aluno.avatar.toString() }}>
            </Image>
            <Text style={style.alunoNome}>
                {aluno.firstName} {aluno.lastName}
            </Text>
        </View>
    )
}
const style = StyleSheet.create({
    alunoDetails: {
        padding: 10,
        flex: 1,
        flexDirection: 'column',
        justifyContent: 'flex-start',
        alignItems: 'center'
    },
    alunoNome: {
        fontSize: 36,
        fontFamily: 'monospace'
    },
    avatar: { width: 256, height: 256, borderRadius: 100 }
})